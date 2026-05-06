/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.NumberInfoDTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NumOfPersonQueryBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public List<NumberInfoDTO> searchPersonInfo() throws AppException {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 29 */     String sql = "select m.aae140,m.jfrs zznum,m.sjrs sjnum,nvl(n.txrs,0) txnum from (select x.aae140,sum(decode(sign(x.eab023-y.sjrs),1,x.eab023,y.sjrs)) jfrs,sum(y.sjrs) sjrs from ab02 x, (select b.aaz001,a.aae140,count(distinct a.aac001) sjrs from ac02 a,ac20 b where a.aaz159=b.aaz159 and a.aac008='1' and b.aac031='1' and a.eac070='0' and a.aae140 in ('10','11','20','30','40','50') group by b.aaz001,a.aae140) y where x.aaz001=y.aaz001 and x.aae140=y.aae140 group by x.aae140) m, (select eae003 aae140,count(*) txrs from ac60 where eae003 in ('10','11') and aae116='0' group by eae003) n where m.aae140=n.aae140(+)";
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     List<NumberInfoDTO> items = new ArrayList<NumberInfoDTO>();
/* 37 */     NumberInfoDTO dto = null;
/*    */     
/* 39 */     CommonQueryBS query = new CommonQueryBS();
/* 40 */     query.setConnection(sess.connection());
/* 41 */     query.setQuerySQL(sql);
/* 42 */     Vector<?> vector = query.query();
/* 43 */     Iterator<?> iterator = vector.iterator();
/* 44 */     while (iterator.hasNext()) {
/* 45 */       HashMap tmp = (HashMap)iterator.next();
/* 46 */       dto = new NumberInfoDTO();
/* 47 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 48 */       items.add(dto);
/*    */     } 
/*    */     
/* 51 */     return items;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 67 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\NumOfPersonQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
