/*     */ package WEB.com.insigma.siis.local.business.ygzwutil.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ygsj;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgNewBS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.persistence.HibernateHelper;
/*     */ import java.util.List;
/*     */ import java.util.TimerTask;
/*     */ import javax.servlet.ServletContext;
/*     */ 
/*     */ 
/*     */ public class ScheduledExceutorTest2
/*     */   extends TimerTask
/*     */ {
/*     */   private static boolean isRunning = false;
/*  20 */   private ServletContext jobName = null;
/*     */ 
/*     */   
/*     */   public ScheduledExceutorTest2(ServletContext jobName) {
/*  24 */     this.jobName = jobName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void run() {
/*  29 */     HBSession sess = null;
/*     */     try {
/*  31 */       sess = HBUtil.getHBSession();
/*  32 */       if (!isRunning) {
/*  33 */         isRunning = true;
/*  34 */         List<Ygsj> Ygsjlist = sess.createQuery("from Ygsj where flag='0' or(flag='1' and PHASECODE<>'05')").list();
/*  35 */         if (Ygsjlist.size() > 0) {
/*  36 */           for (int i = 0; i < Ygsjlist.size(); i++) {
/*  37 */             List<Aa10> Aa10list = sess.createQuery("from Aa10 where aaa100='YGFLAG' and aaa102='1'").list();
/*  38 */             if (Aa10list.size() == 0) {
/*     */               break;
/*     */             }
/*  41 */             Ygsj yg = Ygsjlist.get(i);
/*  42 */             YgDTO ygdto = new YgDTO();
/*     */             try {
/*  44 */               CopyIgnoreProperty.copy(yg, ygdto);
/*  45 */             } catch (Exception e) {
/*     */               
/*  47 */               e.printStackTrace();
/*     */             } 
/*  49 */             String functionid = ygdto.getFunctionid().substring(0, 3);
/*  50 */             String ret = "";
/*  51 */             YgNewBS bs = new YgNewBS();
/*     */             
/*     */             try {
/*  54 */               if (yg.getPhasecode() == null || yg.getPhasecode().equals("") || yg.getPhasecode().equals("01")) {
/*  55 */                 ret = bs.shenbao(ygdto);
/*  56 */                 bs.update(yg.getYg001(), "01", ret);
/*     */                 
/*  58 */                 if (ret.equals("1")) {
/*  59 */                   ygdto.setFunctionid(functionid.concat("02"));
/*  60 */                   ret = bs.shouli(ygdto);
/*  61 */                   bs.update(yg.getYg001(), "02", ret);
/*     */                   
/*  63 */                   if (ret.equals("1")) {
/*  64 */                     ygdto.setFunctionid(functionid.concat("03"));
/*  65 */                     ret = bs.banli(ygdto);
/*  66 */                     bs.update(yg.getYg001(), "03", ret);
/*     */                     
/*  68 */                     if (ret.equals("1")) {
/*  69 */                       ygdto.setFunctionid(functionid.concat("04"));
/*  70 */                       ret = bs.banjie(ygdto);
/*  71 */                       bs.update(yg.getYg001(), "04", ret);
/*     */                       
/*  73 */                       if (ret.equals("1")) {
/*  74 */                         ygdto.setFunctionid(functionid.concat("05"));
/*  75 */                         ret = bs.songda(ygdto);
/*  76 */                         bs.update(yg.getYg001(), "05", ret);
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*  81 */               } else if (yg.getPhasecode().equals("02")) {
/*     */                 
/*  83 */                 ygdto.setFunctionid(functionid.concat("02"));
/*  84 */                 ret = bs.shouli(ygdto);
/*  85 */                 bs.update(yg.getYg001(), "02", ret);
/*     */                 
/*  87 */                 if (ret.equals("1")) {
/*  88 */                   ygdto.setFunctionid(functionid.concat("03"));
/*  89 */                   ret = bs.banli(ygdto);
/*  90 */                   bs.update(yg.getYg001(), "03", ret);
/*     */                   
/*  92 */                   if (ret.equals("1")) {
/*  93 */                     ygdto.setFunctionid(functionid.concat("04"));
/*  94 */                     ret = bs.banjie(ygdto);
/*  95 */                     bs.update(yg.getYg001(), "04", ret);
/*     */                     
/*  97 */                     if (ret.equals("1")) {
/*  98 */                       ygdto.setFunctionid(functionid.concat("05"));
/*  99 */                       ret = bs.songda(ygdto);
/* 100 */                       bs.update(yg.getYg001(), "05", ret);
/*     */                     } 
/*     */                   } 
/*     */                 } 
/* 104 */               } else if (yg.getPhasecode().equals("03")) {
/* 105 */                 ygdto.setFunctionid(functionid.concat("03"));
/* 106 */                 ret = bs.banli(ygdto);
/* 107 */                 bs.update(yg.getYg001(), "03", ret);
/*     */                 
/* 109 */                 if (ret.equals("1")) {
/* 110 */                   ygdto.setFunctionid(functionid.concat("04"));
/* 111 */                   ret = bs.banjie(ygdto);
/* 112 */                   bs.update(yg.getYg001(), "04", ret);
/*     */                   
/* 114 */                   if (ret.equals("1")) {
/* 115 */                     ygdto.setFunctionid(functionid.concat("05"));
/* 116 */                     ret = bs.songda(ygdto);
/* 117 */                     bs.update(yg.getYg001(), "05", ret);
/*     */                   }
/*     */                 
/*     */                 } 
/* 121 */               } else if (yg.getPhasecode().equals("04")) {
/* 122 */                 ygdto.setFunctionid(functionid.concat("04"));
/* 123 */                 ret = bs.banjie(ygdto);
/* 124 */                 bs.update(yg.getYg001(), "04", ret);
/*     */                 
/* 126 */                 if (ret.equals("1")) {
/* 127 */                   ygdto.setFunctionid(functionid.concat("05"));
/* 128 */                   ret = bs.songda(ygdto);
/* 129 */                   bs.update(yg.getYg001(), "05", ret);
/*     */                 }
/*     */               
/* 132 */               } else if (yg.getPhasecode().equals("05")) {
/* 133 */                 ygdto.setFunctionid(functionid.concat("05"));
/* 134 */                 ret = bs.songda(ygdto);
/* 135 */                 bs.update(yg.getYg001(), "05", ret);
/*     */               }
/*     */             
/* 138 */             } catch (Exception e) {
/*     */               
/* 140 */               e.getStackTrace();
/*     */             } 
/*     */           } 
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 148 */         isRunning = false;
/*     */       } else {
/* 150 */         this.jobName.log("涓婁竴娆′换鍔℃墽琛岃繕鏈粨鏉?);
/*     */       } 
/* 152 */       sess.flush();
/*     */     } finally {
/* 154 */       if (sess != null)
/* 155 */         HibernateHelper.closeSession(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\bs\ScheduledExceutorTest2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
