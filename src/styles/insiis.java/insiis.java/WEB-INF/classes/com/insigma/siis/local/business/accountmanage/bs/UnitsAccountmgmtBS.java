/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AlertRetireDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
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
/*     */ public class UnitsAccountmgmtBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(AlertRetireDTO dto) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  41 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  42 */     Date aae036new = DateUtil.compactStringToDate(String.valueOf(dto.getAae036()) + "01");
/*  43 */     Long aae079 = Long.valueOf(dto.getAae036());
/*  44 */     Long aae035 = Long.valueOf(dto.getAae035());
/*  45 */     Query query_ac43 = sess.createQuery("from Ac43 where aaz001=:aaz001 and aae003=:aae003 and aae078='0' and aae017='0' and eac002='0' and aab033='2'");
/*  46 */     query_ac43.setLong("aaz001", dto.getAaz001_1().longValue());
/*  47 */     query_ac43.setLong("aae003", aae035.longValue());
/*  48 */     List<Ac43> ac43Lst = query_ac43.list();
/*  49 */     if (ac43Lst != null && !ac43Lst.isEmpty()) {
/*  50 */       for (int i = 0; i < ac43Lst.size(); i++) {
/*  51 */         Ac43 ac43 = new Ac43();
/*  52 */         ac43 = ac43Lst.get(i);
/*  53 */         ac43.setAae079(aae036new);
/*  54 */         ac43.setAae078("1");
/*  55 */         sess.update(ac43);
/*     */       } 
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
/*  88 */       Query query_ab10 = sess.createQuery("from Ab10 where aaz001=:aaz001 and aae002=:aae002 and aae078='0' and aae017='0' and aab033='2'");
/*  89 */       query_ab10.setLong("aaz001", dto.getAaz001_1().longValue());
/*  90 */       query_ab10.setLong("aae002", aae035.longValue());
/*  91 */       List<Ab10> ab10Lst = query_ab10.list();
/*  92 */       if (ab10Lst != null && !ab10Lst.isEmpty()) {
/*  93 */         for (int j = 0; j < ab10Lst.size(); j++) {
/*  94 */           Ab10 ab10 = new Ab10();
/*  95 */           ab10 = ab10Lst.get(j);
/*  96 */           ab10.setAae079(aae079);
/*  97 */           ab10.setAae078("1");
/*  98 */           ab10.setAae011(name);
/*  99 */           ab10.setAae036(HBUtil.getSysdate());
/* 100 */           sess.update(ab10);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 126 */       throw new AppException("璇ュ崟浣嶅湪" + dto.getAae035() + "娌℃湁鏈埌璐︾殑鏁版嵁锛?);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 131 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\UnitsAccountmgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
