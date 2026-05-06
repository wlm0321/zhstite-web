/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icnb;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jubaofuneralsubsidylist.JubaoFuneralSubsidyListDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JubaoFuneralSubsidyListBS
/*    */   extends BSSupport
/*    */ {
/*    */   JubaoFuneralSubsidyListDTO jubaofuneralsubsidylistDTO;
/*    */   
/*    */   public Double findAaa038(String aae031) throws NumberFormatException, AppException {
/* 22 */     Double aaa038 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("1290", Long.valueOf(aae031)));
/* 23 */     return aaa038;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Icnb> findAac001BS(Long aac001) throws AppException {
/* 28 */     Query query = HBUtil.getHBSession().createQuery("from Icnb a where a.aac001=:aac001");
/* 29 */     query.setLong("aac001", aac001.longValue());
/* 30 */     List<Icnb> icnbLst = query.list();
/* 31 */     if (icnbLst == null || icnbLst.isEmpty()) {
/* 32 */       return null;
/*    */     }
/* 34 */     return icnbLst;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setJubaoFuneralSubsidyListDTO(JubaoFuneralSubsidyListDTO setDTO) {
/* 40 */     this.jubaofuneralsubsidylistDTO = setDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 48 */     HBSession sess = HBUtil.getHBSession();
/* 49 */     Icnb icnb = (Icnb)sess.load(Icnb.class, aaz308);
/*    */   }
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save(JubaoFuneralSubsidyListDTO saveDTO) throws AppException {
/* 75 */     Icnb icnb = new Icnb();
/* 76 */     HBSession sess = HBUtil.getHBSession();
/* 77 */     BeanUtil.propertyCopy(saveDTO, icnb);
/* 78 */     sess.save(icnb);
/* 79 */     return null;
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JubaoFuneralSubsidyListBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
