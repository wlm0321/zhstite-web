/*    */ package WEB.com.insigma.siis.local.business.transfer.entity;
/*    */ 
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.transfer.entity.Head;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HeadEntity
/*    */ {
/*    */   private String baowenbanhao;
/*    */   private String date;
/*    */   private String gongneng;
/*    */   
/*    */   public HeadEntity() {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     List<Head> li_head = sess.createQuery("from Head ").list();
/*    */     
/* 22 */     Date now = new Date();
/* 23 */     SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
/* 24 */     this.date = dateFormat.format(now);
/* 25 */     this.aab301 = "330499";
/*    */     
/* 27 */     if (li_head.size() > 0) {
/* 28 */       this.baowenbanhao = ((Head)li_head.get(0)).getBwbbh();
/* 29 */       this.aab301banhao = ((Head)li_head.get(0)).getXzqhbbh();
/*    */     } 
/*    */   } private String aab301; private int jilushu; private int jiluzongshu; private String aab301banhao;
/*    */   public String getBaowenbanhao() {
/* 33 */     return this.baowenbanhao;
/*    */   }
/*    */   public void setBaowenbanhao(String baowenbanhao) {
/* 36 */     this.baowenbanhao = baowenbanhao;
/*    */   }
/*    */   public String getDate() {
/* 39 */     return this.date;
/*    */   }
/*    */   public void setDate(String date) {
/* 42 */     this.date = date;
/*    */   }
/*    */   public String getGongneng() {
/* 45 */     return this.gongneng;
/*    */   }
/*    */   public void setGongneng(String gongneng) {
/* 48 */     this.gongneng = gongneng;
/*    */   }
/*    */   public String getAab301() {
/* 51 */     return this.aab301;
/*    */   }
/*    */   public void setAab301(String aab301) {
/* 54 */     this.aab301 = aab301;
/*    */   }
/*    */   public int getJilushu() {
/* 57 */     return this.jilushu;
/*    */   }
/*    */   public void setJilushu(int jilushu) {
/* 60 */     this.jilushu = jilushu;
/*    */   }
/*    */   public int getJiluzongshu() {
/* 63 */     return this.jiluzongshu;
/*    */   }
/*    */   public void setJiluzongshu(int jiluzongshu) {
/* 66 */     this.jiluzongshu = jiluzongshu;
/*    */   }
/*    */   public String getAab301banhao() {
/* 69 */     return this.aab301banhao;
/*    */   }
/*    */   public void setAab301banhao(String aab301banhao) {
/* 72 */     this.aab301banhao = aab301banhao;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\entity\HeadEntity.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
