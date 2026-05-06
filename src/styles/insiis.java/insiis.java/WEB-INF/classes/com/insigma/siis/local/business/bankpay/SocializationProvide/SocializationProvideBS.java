/*    */ package WEB.com.insigma.siis.local.business.bankpay.SocializationProvide;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BANKParam;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BANKService;
/*    */ import com.insigma.siis.local.module.bankpay.SocializationProvide.BankInfoDto;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SocializationProvideBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Long send1101(String aae008, Long aae002) throws AppException {
/* 32 */     Long linkid = (new BANKParam()).getLinkid();
/* 33 */     BANKService service = new BANKService();
/* 34 */     service.send1101(linkid, aae008, aae002);
/* 35 */     return linkid;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PageQueryData getBankInfo(SearchDTO searchDTO, String aae008, String aae002) throws AppException {
/* 46 */     String sql = "select a.AAC001,a.AAC003,a.AAE135,a.AAE008,a.EAD052,a.EAZ049,a.AAE010,a.AAE009,a.EAC046,a.EAD057,a.EAD058 from adb6 a where nvl(a.ead056,'0')='0' and ";
/* 47 */     if (aae008 == null || aae008.equals("")) {
/* 48 */       throw new AppException("閾惰涓嶈兘涓虹┖");
/*    */     }
/* 50 */     sql = String.valueOf(sql) + "a.aae008=" + aae008 + " ";
/*    */     
/* 52 */     if (aae002 == null || aae002.equals("")) {
/* 53 */       throw new AppException("寮€濮嬫椂闂翠笉鑳戒负绌?);
/*    */     }
/* 55 */     sql = String.valueOf(sql) + "and to_char(a.aae036,'yyyymm')=" + aae002 + " ";
/*    */     
/* 57 */     CommQueryBS bs = new CommQueryBS();
/* 58 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */   public BankInfoDto getBankInfoSum(String aae008, String aae002) throws AppException {
/* 61 */     String sql = "select count(1) sumpeople,sum(eac046) summoney from adb6 a where nvl(a.ead056,'0')='0' and ";
/* 62 */     if (aae008 == null || aae008.equals("")) {
/* 63 */       throw new AppException("閾惰涓嶈兘涓虹┖");
/*    */     }
/* 65 */     sql = String.valueOf(sql) + "a.aae008=" + aae008 + " ";
/*    */     
/* 67 */     if (aae002 == null || aae002.equals("")) {
/* 68 */       throw new AppException("寮€濮嬫椂闂翠笉鑳戒负绌?);
/*    */     }
/* 70 */     sql = String.valueOf(sql) + "and to_char(a.aae036,'yyyymm')=" + aae002 + " ";
/*    */ 
/*    */     
/* 73 */     HBSession sess = HBUtil.getHBSession();
/* 74 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/* 75 */     Object[] list = (Object[])sQLQuery.uniqueResult();
/* 76 */     BankInfoDto dto = new BankInfoDto();
/* 77 */     if (list != null) {
/*    */       
/* 79 */       dto.setSumpeople(Double.valueOf(list[0].toString()));
/* 80 */       dto.setSummoney(Double.valueOf(list[1].toString()));
/* 81 */       return dto;
/*    */     } 
/*    */     
/* 84 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\bankpay\SocializationProvide\SocializationProvideBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
