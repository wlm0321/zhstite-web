/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBInsTerminateRecoverDTO;
/*    */ import com.insigma.siis.local.business.oldage.entity.Acj1;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JBInsTerminateRecoverBS
/*    */   extends BSSupport
/*    */ {
/*    */   private JBInsTerminateRecoverDTO jbrecoverdto;
/*    */   private Acj1 acj1;
/*    */   
/*    */   public JBInsTerminateRecoverDTO getJbrecoverdto() {
/* 26 */     return this.jbrecoverdto;
/*    */   }
/*    */   
/*    */   public void setJbrecoverdto(JBInsTerminateRecoverDTO jbrecoverdto) {
/* 30 */     this.jbrecoverdto = jbrecoverdto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void checkPerson(Long aac001) throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='10' order by a.aaz159 desc");
/* 42 */     query.setLong("aac001", aac001.longValue());
/* 43 */     List<Ac02> list = query.list();
/* 44 */     if (list.size() < 1) {
/* 45 */       throw new AppException("璇ヤ汉鍛樻湭鍙備繚浼佷笟鍏昏€侊紒");
/*    */     }
/* 47 */     if (!((Ac02)list.get(0)).getAac008().equals("4")) {
/* 48 */       throw new AppException("璇ヤ汉鍛樹紒涓氬吇鑰佸弬淇濈姸鎬佹湭缁堟锛屼笉鍏佽杩涜鍩庝埂灞呬繚鍐嶅弬淇濇搷浣滐紒");
/*    */     }
/* 50 */     query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140='12'");
/* 51 */     query.setLong("aac001", aac001.longValue());
/* 52 */     List<Ac43> list_Ac43 = query.list();
/* 53 */     if (list_Ac43.size() < 1) {
/* 54 */       throw new AppException("璇ヤ汉鍛樺眳淇濅笉瀛樺湪缂磋垂璁板綍锛屼笉鍏佽杩涜鍩庝埂灞呬繚鍐嶅弬淇濇搷浣?);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save() throws AppException {
/* 62 */     Acj1 acj1 = new Acj1();
/* 63 */     BeanUtil.propertyCopy(this.jbrecoverdto, acj1);
/* 64 */     acj1.setAae002((new SysCal()).getOpym());
/* 65 */     HBUtil.getHBSession().save(acj1);
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 69 */     this.acj1 = (Acj1)HBUtil.getHBSession().load(Acj1.class, aaz308);
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {
/* 73 */     HBSession sess = HBUtil.getHBSession();
/* 74 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('17','12') and a.aac008='4' and a.eac070='0'");
/* 75 */     query.setLong("aac001", this.acj1.getAac001().longValue());
/* 76 */     List<Ac02> list = query.list();
/* 77 */     if (list.size() != 2) {
/* 78 */       throw new AppException("璇ヤ汉鍛樺師鍏堝眳淇濈粓姝俊鎭紓甯革紝涓嶅厑璁歌繘琛屽啀鍙備繚鎿嶄綔锛?);
/*    */     }
/* 80 */     for (Ac02 ac02 : list) {
/* 81 */       ac02.setAac008("1");
/* 82 */       sess.update(ac02);
/* 83 */       query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz159=:aaz159 order by a.aaz157 desc");
/* 84 */       query.setLong("aac001", this.acj1.getAac001().longValue());
/* 85 */       query.setLong("aaz159", ac02.getAaz159().longValue());
/* 86 */       Ac20 ac20 = query.list().get(0);
/* 87 */       ac20.setAac031("1");
/* 88 */       sess.update(ac20);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBInsTerminateRecoverBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
