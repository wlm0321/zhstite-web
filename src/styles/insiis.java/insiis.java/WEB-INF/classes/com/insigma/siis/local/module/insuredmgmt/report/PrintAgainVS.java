/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.report;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.ICN20;
/*    */ import com.insigma.siis.local.module.insuredmgmt.report.PrintItemDto;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PrintAgainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PrintItemDto> getPrintItemByAac001(Long aac001) throws AppException {
/* 27 */     HBSession session = HBUtil.getHBSession();
/* 28 */     String hql = "from Ac01 where aac001 = :aac001 ";
/* 29 */     Query query = session.createQuery(hql);
/* 30 */     query.setLong("aac001", aac001.longValue());
/* 31 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/*    */     
/* 33 */     List<ICN20> icn20List = getICN20List(aac001);
/* 34 */     List<PrintItemDto> dtoList = new ArrayList<PrintItemDto>();
/* 35 */     PrintItemDto dto = null;
/* 36 */     for (ICN20 icn20 : icn20List) {
/* 37 */       dto = new PrintItemDto();
/* 38 */       dto.setIcn200(icn20.getIcn200());
/* 39 */       dto.setAac001(aac001);
/* 40 */       dto.setAac003(ac01.getAac003());
/* 41 */       dto.setAae135(ac01.getAae135());
/* 42 */       dto.setIcn210(icn20.getIcn210());
/* 43 */       dto.setAaa121(icn20.getAaa121());
/* 44 */       dto.setAae036(DateUtil.dateToNormalStringNew(icn20.getAae036()));
/* 45 */       dtoList.add(dto);
/*    */     } 
/* 47 */     return dtoList;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getReportData(Long icn200) throws AppException {
/* 58 */     HBSession session = HBUtil.getHBSession();
/* 59 */     ICN20 icn20 = (ICN20)session.get(ICN20.class, icn200);
/*    */     
/* 61 */     String dataJson = icn20.getIcn211().toUpperCase();
/* 62 */     String printMap = dataJson.replace("{", "").replace("}", "");
/* 63 */     return printMap;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private List<ICN20> getICN20List(Long aac001) throws AppException {
/* 73 */     HBSession session = HBUtil.getHBSession();
/* 74 */     String hql = "from ICN20 where aac001 = :aac001 ";
/* 75 */     Query query = session.createQuery(hql);
/* 76 */     query.setLong("aac001", aac001.longValue());
/* 77 */     return query.list();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\report\PrintAgainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
