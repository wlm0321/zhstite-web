/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.basicinformationalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSaveDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InformationAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public HZYLBackDTO getACN2(Long aac001) throws AppException {
/*  72 */     return (new HZYLnewpeopleBS()).getACN2(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(HZYLSaveDTO dto) throws AppException {
/*  80 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  81 */     Long aaz002 = null;
/*     */     try {
/*  83 */       aaz002 = BusinessLogBS.initializeBusLog("N20002", "1");
/*  84 */     } catch (Exception e) {
/*  85 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  87 */     dto.setAaz002(aaz002);
/*     */     
/*  89 */     HZYLnewpeopleBS bs = new HZYLnewpeopleBS();
/*  90 */     bs.save1(dto);
/*  91 */     AuditManager.addAudit(aaz002);
/*  92 */     return aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     Query queryAa50 = sess.createQuery("from Aa50 where aaz002=:aaz002");
/*  99 */     queryAa50.setLong("aaz002", aaz002.longValue());
/* 100 */     List<Aa50> aa50List = queryAa50.list();
/* 101 */     if (aa50List.size() > 0) {
/* 102 */       Long aac001 = null;
/*     */       
/* 104 */       Query queryAc30 = sess.createQuery("from Ac30 where aaz308=:aaz308");
/* 105 */       queryAc30.setLong("aaz308", ((Aa50)aa50List.get(0)).getAaz308().longValue());
/* 106 */       List<Ac30> ac30List = queryAc30.list();
/* 107 */       if (ac30List.size() > 0) {
/* 108 */         aac001 = ((Ac30)ac30List.get(0)).getAac001();
/* 109 */         Query queryAc31 = sess.createQuery("from Ac31 where aaz308=:aaz308");
/* 110 */         queryAc31.setLong("aaz308", ((Aa50)aa50List.get(0)).getAaz308().longValue());
/* 111 */         List<Ac31> ac31List = queryAc31.list();
/* 112 */         if (ac31List.size() > 0) {
/* 113 */           Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/* 114 */           queryAc01.setLong("aac001", aac001.longValue());
/* 115 */           List<Ac01> ac01List = queryAc01.list();
/* 116 */           if (ac01List.size() > 0) {
/* 117 */             ((Ac01)ac01List.get(0)).setAac003(((Ac31)ac31List.get(0)).getAae124());
/* 118 */             sess.save(ac01List.get(0));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\basicinformationalter\InformationAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
