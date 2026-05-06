/*    */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterBS;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If04;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class InfoAlterBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(If01 if01, Long aaz002) throws AppException {
/* 22 */     HBSession sess = HBUtil.getHBSession();
/* 23 */     Long aaz308 = null;
/*    */     try {
/* 25 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IF01");
/* 26 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 29 */     SysCal syscal = new SysCal();
/* 30 */     if01.setAae002(syscal.getOpym());
/* 31 */     if01.setAae036(HBUtil.getSysdate());
/* 32 */     if01.setAaz308(aaz308);
/* 33 */     if01.setIfa009("0");
/*    */     
/* 35 */     Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001");
/* 36 */     queryIf01.setLong("aac001", if01.getAac001().longValue());
/* 37 */     List<If01> if01List = queryIf01.list();
/* 38 */     if (if01List.size() > 0) {
/* 39 */       List<ArchivesAlterDetailDTO> list = null;
/* 40 */       list = ArchivesAlterBS.propertyCompare(if01List.get(0), if01, "IF01");
/* 41 */       for (int j = 0; j < list.size(); j++) {
/* 42 */         If04 if04 = new If04();
/* 43 */         aaz308 = null;
/*    */         try {
/* 45 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IF04");
/* 46 */         } catch (Exception exception) {}
/*    */ 
/*    */         
/* 49 */         if04.setAaz308(aaz308);
/* 50 */         if04.setAac001(if01.getAac001());
/*    */         
/* 52 */         if04.setAae002(syscal.getOpym());
/* 53 */         if04.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 54 */         if04.setAae036(HBUtil.getSysdate());
/* 55 */         if04.setEae001(((ArchivesAlterDetailDTO)list.get(j)).getEae001());
/* 56 */         if04.setAae122(((ArchivesAlterDetailDTO)list.get(j)).getEae015());
/* 57 */         if04.setAae123(((ArchivesAlterDetailDTO)list.get(j)).getEae017());
/* 58 */         if04.setAae124(((ArchivesAlterDetailDTO)list.get(j)).getEae018());
/* 59 */         if04.setAae121(((ArchivesAlterDetailDTO)list.get(j)).getEae016());
/* 60 */         if04.setIfa014("浜哄憳鍩烘湰淇℃伅淇敼");
/* 61 */         sess.save(if04);
/*    */       } 
/* 63 */       sess.delete(if01List.get(0));
/* 64 */       sess.save(if01);
/*    */     } else {
/*    */       
/* 67 */       throw new AppException("鑾峰彇浜哄憳鐨勯晣琛楅亾淇℃伅鍑洪敊");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\InfoAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
