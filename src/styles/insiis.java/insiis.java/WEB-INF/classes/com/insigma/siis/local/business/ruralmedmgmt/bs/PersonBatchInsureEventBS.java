/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac07;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class PersonBatchInsureEventBS
/*    */   implements IEvent {
/*    */   private RuralMedInsureDTO ruralDTO;
/*    */   
/*    */   public RuralMedInsureDTO getRuralDTO() {
/* 24 */     return this.ruralDTO;
/*    */   }
/*    */   
/*    */   public void setRuralDTO(RuralMedInsureDTO ruralDTO) {
/* 28 */     this.ruralDTO = ruralDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PageQueryData query(SearchDTO searchDTO) throws AppException {
/* 38 */     String sql = searchDTO.getSearchText();
/* 39 */     CommQueryBS bs = new CommQueryBS();
/* 40 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 45 */     String sql = "from Ac06 a where a.aae001=:aae001 and a.eac097='0' and a.eac098='0' and a.eac093='0' and (a.eac048<>'0' or a.eac094<>'0' or a.eac095<>'0' or a.eac096<>'0') and a.eac100='0'";
/*    */     
/* 47 */     if (this.ruralDTO.getEaz076() == null || this.ruralDTO.getEaz076().equals("")) {
/* 48 */       sql = String.valueOf(sql) + " and a.eaz076 in (select b.aaa102 from Aa10 b where b.aaa100='EAZ076' and b.aaa105 =:eab009)";
/*    */     } else {
/*    */       
/* 51 */       sql = String.valueOf(sql) + " and a.eaz076 =:eaz076";
/*    */     } 
/* 53 */     HBSession sess = HBUtil.getHBSession();
/*    */ 
/*    */     
/* 56 */     Query query = sess.createQuery(sql);
/* 57 */     query.setLong("aae001", this.ruralDTO.getAae001().longValue());
/* 58 */     if (this.ruralDTO.getEaz076() == null || this.ruralDTO.getEaz076().equals("")) {
/* 59 */       query.setString("eab009", this.ruralDTO.getEab009());
/*    */     } else {
/*    */       
/* 62 */       query.setString("eaz076", this.ruralDTO.getEaz076());
/*    */     } 
/*    */ 
/*    */     
/* 66 */     List<Ac06> list = query.list();
/* 67 */     if (list.size() <= 0) {
/* 68 */       throw new AppException("璇ユ潙灞呭浼氭病鏈夋湭鍙備繚鐨勭壒娈婁汉鍛?);
/*    */     }
/* 70 */     Query queryAan1 = sess.createQuery("select a.aaz289 from Aan1 a where a.id.aae140=:aae140 and a.id.eae049=:eae049");
/* 71 */     queryAan1.setString("aae140", "25");
/* 72 */     queryAan1.setString("eae049", "1");
/* 73 */     List<Long> listAaz289 = queryAan1.list();
/* 74 */     Long aaz289 = listAaz289.get(0);
/* 75 */     if (listAaz289.size() <= 0) {
/* 76 */       throw new AppException("鏈壘鍒板緛缂磋鍒欏弬鏁?);
/*    */     }
/* 78 */     for (Ac06 i : list) {
/* 79 */       Ac07 ac07 = new Ac07();
/* 80 */       BeanUtil.propertyCopy(i, ac07);
/* 81 */       ac07.setEaz090("25");
/* 82 */       ac07.setAaz289(aaz289);
/* 83 */       ac07.setEac114("1");
/* 84 */       BusinessEventDTO eventDTO = new BusinessEventDTO();
/* 85 */       eventDTO.setAaz002(this.ruralDTO.getBusinessID());
/* 86 */       eventDTO.setAaz309("AC07");
/* 87 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDTO);
/* 88 */       ac07.setAaz308(aaz308);
/* 89 */       sess.save(ac07);
/*    */       
/* 91 */       i.setEac100("1");
/* 92 */       sess.update(i);
/*    */     } 
/* 94 */     return null;
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\PersonBatchInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
