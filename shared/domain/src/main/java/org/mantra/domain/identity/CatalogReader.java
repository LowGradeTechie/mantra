package org.mantra.domain.identity;
import java.util.*;
import java.util.concurrent.Future;
import org.mantra.domain.data.StoreResult;

public interface CatalogReader {
    enum View { LIBRARY, FAVORITES, CHAPTERS, PREFIX }
    final class Query {
        public final View view;
        public final MediaKeys.Medium medium;
        public final int category;
        public final UUID edition;
        public final String prefix,source,catalog;
        public final long grant,epoch;
        public Query(View view,MediaKeys.Medium medium,int category,UUID edition,String prefix,
                     String source,String catalog,long grant,long epoch) {
            this.view=view; this.medium=medium; this.category=category; this.edition=edition;
            this.prefix=view==View.PREFIX?new TitleKeys(prefix).strict:"";
            this.source=source; this.catalog=catalog; this.grant=grant; this.epoch=epoch;
            if(view==View.CHAPTERS) MediaKeys.require(edition);
            if(view==View.PREFIX || view==View.CHAPTERS) { MediaKeys.key(source); MediaKeys.key(catalog); }
        }
        public String fingerprint() {
            return MediaKeys.tuple(view.name(),medium.name(),""+category,""+edition,prefix,source,catalog,""+grant,""+epoch);
        }
    }
    final class Row {
        public final UUID root,original;
        public final String label;
        public final MediaKeys.Listing listing;
        public Row(UUID root,UUID original,String label,MediaKeys.Listing listing) {
            this.root=root; this.original=original; this.label=label; this.listing=listing;
        }
    }
    final class Page {
        public final List<Row> rows;
        public final ProjectionCursor next;
        public final boolean pending;
        public Page(List<Row> rows,ProjectionCursor next,boolean pending) {
            this.rows=Collections.unmodifiableList(new ArrayList<>(rows)); this.next=next; this.pending=pending;
        }
    }
    Future<StoreResult<Page>> page(Query query,ProjectionCursor cursor,int limit);
}
