/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.DeathDataCheckDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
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
/*     */ public class DeathDataCheckBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<DeathDataCheckDTO> check(List<DeathDataCheckDTO> items) throws AppException {
/*  30 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  32 */     for (DeathDataCheckDTO dto : items) {
/*     */       
/*  34 */       StringBuffer hql = new StringBuffer("select Distinct a.aac001,a.eac001 from Ac01 a, Ac02 b, Ac20 c where a.aac001=b.aac001 and b.aaz159=c.aaz159 and b.eac070='0' and b.aac008='1' and c.aac031='1' and a.aae135=:aae135 and a.aac003=:aac003");
/*     */ 
/*     */       
/*  37 */       String hql_str = hql.toString();
/*  38 */       Query query = session.createQuery(hql_str);
/*  39 */       query.setString("aac003", dto.getAac003());
/*  40 */       query.setString("aae135", dto.getAae135());
/*     */       
/*  42 */       Iterator<?> iterator = query.iterate();
/*  43 */       int i = 0;
/*  44 */       if (iterator.hasNext()) {
/*  45 */         while (iterator.hasNext()) {
/*  46 */           if (i > 0) {
/*  47 */             Object[] arrayOfObject = (Object[])iterator.next();
/*  48 */             dto.setAac001((Long)arrayOfObject[0]);
/*  49 */             dto.setFlag("0");
/*  50 */             dto.setErrorMessage("瀛樺湪澶氭潯鍩烘湰淇℃伅"); continue;
/*     */           } 
/*  52 */           Object[] tmp = (Object[])iterator.next();
/*  53 */           dto.setAac001((Long)tmp[0]);
/*  54 */           dto.setEac001((String)tmp[1]);
/*  55 */           dto.setFlag("1");
/*  56 */           i++;
/*     */         } 
/*     */         continue;
/*     */       } 
/*  60 */       dto.setFlag("0");
/*  61 */       dto.setErrorMessage("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦?鎴栦笉鏄甯哥即璐圭姸鎬?);
/*     */     } 
/*     */ 
/*     */     
/*  65 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(Long aac001) throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     Query query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  77 */     query.setLong("aac001", aac001.longValue());
/*  78 */     List<Ac01> list = query.list();
/*  79 */     if (list.size() <= 0) {
/*  80 */       throw new AppException("鏈壘鍒颁汉鍛樹俊鎭?);
/*     */     }
/*  82 */     Ac01 ac01 = list.get(0);
/*  83 */     ac01.setAae013(String.valueOf(ac01.getAae013()) + "姝讳骸浜哄憳鎵归噺涓柇锛?);
/*  84 */     sess.update(ac01);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<InsureDTO> queryAc20(Long aac001) throws AppException {
/*  89 */     List<InsureDTO> list = new ArrayList<InsureDTO>();
/*  90 */     HBSession session = HBUtil.getHBSession();
/*  91 */     Query query = session.createQuery("from Ac20 a where a.aac031='1' and a.aac001=:aac001");
/*  92 */     query.setLong("aac001", aac001.longValue());
/*  93 */     List<Ac20> listAc20 = query.list();
/*  94 */     for (Ac20 i : listAc20) {
/*  95 */       InsureDTO insureDto = new InsureDTO();
/*     */ 
/*     */ 
/*     */       
/*  99 */       insureDto.setAae140(i.getAae140());
/* 100 */       insureDto.setAab033(i.getAab033());
/* 101 */       insureDto.setAaz289(i.getAaz289());
/* 102 */       list.add(insureDto);
/*     */     } 
/* 104 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\DeathDataCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
