/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.projectisregisteredchange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab08;
/*     */ import com.insigma.siis.local.module.oldagemgmt.projectisregistered.ProjectIsRegisteredDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/*     */ public class ProjectIsRegisteredChangeBS
/*     */ {
/*     */   public ProjectIsRegisteredDTO getAllOrginfo(String aab001) throws AppException {
/*  61 */     HBSession session = HBUtil.getHBSession();
/*  62 */     ProjectIsRegisteredDTO dto = new ProjectIsRegisteredDTO();
/*  63 */     Ab01 ab01 = getOrgInfo(aab001);
/*     */ 
/*     */     
/*  66 */     CopyEventBeanExtends.copy(ab01, dto);
/*     */     
/*  68 */     Query query_ab08 = session.createQuery("from Ab08 where aaz001=:aaz001");
/*  69 */     query_ab08.setLong("aaz001", ab01.getAaz001().longValue());
/*  70 */     Ab08 ab08 = (Ab08)query_ab08.uniqueResult();
/*  71 */     if (ab08 != null)
/*  72 */       CopyEventBeanExtends.copy(ab08, dto); 
/*  73 */     String eae278 = ab08.getEae278().toString();
/*  74 */     dto.setEae278(String.valueOf(eae278.substring(0, 4)) + "-" + eae278.substring(4, 6) + "-" + eae278.substring(6, 8));
/*  75 */     String eae285 = ab08.getEae285().toString();
/*  76 */     dto.setEae285(String.valueOf(eae285.substring(0, 4)) + "-" + eae285.substring(4, 6) + "-" + eae285.substring(6, 8));
/*  77 */     String eae287 = ab08.getEae287().toString();
/*  78 */     dto.setEae287(String.valueOf(eae287.substring(0, 4)) + "-" + eae287.substring(4, 6) + "-" + eae287.substring(6, 8));
/*  79 */     Ae52 ae52 = (Ae52)session.createQuery("from Ae52 where aaz001=" + dto.getAaz001()).uniqueResult();
/*  80 */     if (ae52 != null) {
/*  81 */       dto.setAae009(ae52.getAae009());
/*     */     }
/*  83 */     Ae10 ae10 = (Ae10)session.createQuery("from Ae10 where aaz001=" + dto.getAaz001()).uniqueResult();
/*  84 */     if (ae10 != null) {
/*  85 */       dto.setAab004(ae10.getAab004());
/*     */       
/*  87 */       dto.setAae045(ae10.getAae045());
/*  88 */       dto.setAae046(ae10.getAae046());
/*     */     } 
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
/* 101 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Ab01 getOrgInfo(String aab001) throws AppException {
/* 106 */     HBSession session = HBUtil.getHBSession();
/* 107 */     Query query = session.createQuery("from Ab01 a where a.aab001='" + aab001 + "'");
/* 108 */     if (query.list().size() <= 0) {
/* 109 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 111 */     Ab01 ab01 = query.list().get(0);
/* 112 */     return ab01;
/*     */   }
/*     */ 
/*     */   
/*     */   public void ProjectIsRegistered(ProjectIsRegisteredDTO dto) throws AppException {
/* 117 */     HBSession sess = HBUtil.getHBSession();
/* 118 */     Ab08 ab08 = (Ab08)sess.createQuery("from Ab08 where aaz001=" + dto.getAaz001()).uniqueResult();
/* 119 */     if (ab08 != null) {
/* 120 */       ab08.setAab005(dto.getAab005());
/* 121 */       ab08.setAab007(dto.getAab007());
/* 122 */       ab08.setAab033(dto.getAab033());
/* 123 */       ab08.setAab034(dto.getAab034());
/* 124 */       ab08.setAae004(dto.getAae004());
/* 125 */       ab08.setAae005(dto.getAae005());
/* 126 */       ab08.setAae006(dto.getAae006());
/* 127 */       ab08.setAae007(dto.getAae007());
/* 128 */       ab08.setAae008(dto.getAae008());
/* 129 */       ab08.setAae009(dto.getAae009());
/* 130 */       ab08.setAae010(dto.getAae010());
/* 131 */       ab08.setAae011(dto.getAae011());
/* 132 */       ab08.setAae058(dto.getAae058());
/* 133 */       ab08.setEae278(Long.valueOf(Long.parseLong(String.valueOf(dto.getEae278().substring(0, 4)) + dto.getEae278().substring(5, 7) + dto.getEae278().substring(8, 10))));
/* 134 */       ab08.setEae285(Long.valueOf(Long.parseLong(String.valueOf(dto.getEae285().substring(0, 4)) + dto.getEae285().substring(5, 7) + dto.getEae285().substring(8, 10))));
/* 135 */       ab08.setEae286(dto.getEae286());
/* 136 */       ab08.setEae286b(dto.getEae286b());
/* 137 */       ab08.setEae287(Long.valueOf(Long.parseLong(String.valueOf(dto.getEae287().substring(0, 4)) + dto.getEae287().substring(5, 7) + dto.getEae287().substring(8, 10))));
/* 138 */       ab08.setEaz049(dto.getEaz049());
/*     */ 
/*     */       
/* 141 */       sess.update(ab08);
/*     */     } 
/*     */ 
/*     */     
/* 145 */     Ae10 ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001=" + dto.getAaz001()).uniqueResult();
/* 146 */     if (ae10 != null) {
/* 147 */       ae10.setAab004(dto.getAab004_1());
/*     */       
/* 149 */       ae10.setAae045(dto.getAae045());
/* 150 */       ae10.setAae046(dto.getAae046());
/* 151 */       sess.update(ae10);
/*     */     } 
/*     */     
/* 154 */     Ae52 ae52 = (Ae52)sess.createQuery("from Ae52 where aaz001=" + dto.getAaz001()).uniqueResult();
/* 155 */     if (ae52 != null) {
/* 156 */       ae52.setAae009(dto.getAae009());
/* 157 */       ae52.setAae010(dto.getAae010());
/* 158 */       sess.update(ae52);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\projectisregisteredchange\ProjectIsRegisteredChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
