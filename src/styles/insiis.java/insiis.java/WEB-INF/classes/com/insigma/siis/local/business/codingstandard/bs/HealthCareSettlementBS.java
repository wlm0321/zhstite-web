/*    */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.codingstandard.entity.Gb09;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.module.codingstandard.healthcaresettlement.HealthCareSettlementDTO;
/*    */ import java.text.ParseException;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HealthCareSettlementBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(HealthCareSettlementDTO dto) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, dto.getGai016());
/* 22 */     Gb09 gb09 = new Gb09();
/* 23 */     gb09.setGai008(ac01.getAac003());
/* 24 */     gb09.setGai009(ac01.getAac004());
/* 25 */     SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
/*    */     
/*    */     try {
/* 28 */       Date date = formatter.parse((String)ac01.getAac006());
/* 29 */       gb09.setGai010(date);
/* 30 */     } catch (ParseException e) {
/*    */       
/* 32 */       e.printStackTrace();
/*    */     } 
/* 34 */     gb09.setGai014(ac01.getAac005());
/* 35 */     gb09.setGai015(dto.getGai015());
/* 36 */     gb09.setGai016(dto.getGai016());
/* 37 */     gb09.setGai018(ac01.getAae006());
/* 38 */     gb09.setGai022(ac01.getAae007());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\HealthCareSettlementBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
