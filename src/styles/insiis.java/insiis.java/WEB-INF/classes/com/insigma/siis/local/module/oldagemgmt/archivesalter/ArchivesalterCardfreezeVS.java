/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.archivesalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.oldage.bs.ArchivesalterCardfreezeBS;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ae07;
/*    */ import com.insigma.siis.local.module.oldagemgmt.archivesalter.ArchivesalterCardfreezeDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArchivesalterCardfreezeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ArchivesalterCardfreezeDTO checkMsg(Long aac001) throws AppException {
/* 20 */     ArchivesalterCardfreezeBS bs = new ArchivesalterCardfreezeBS();
/* 21 */     return bs.checkMsg(aac001);
/*    */   }
/*    */   
/*    */   public void savefreeze(ArchivesalterCardfreezeDTO archivesalterCardfreezeDTO) throws AppException {
/* 25 */     StringBuffer sb = new StringBuffer();
/* 26 */     HBSession session = HBUtil.getHBSession();
/* 27 */     Query query2 = session
/* 28 */       .createQuery("from Ae07 a where a.aac001 =" + archivesalterCardfreezeDTO.getAac001());
/* 29 */     List<Ae07> Ae07Lst = query2.list();
/* 30 */     if (Ae07Lst.size() == 0 && "1".equals(archivesalterCardfreezeDTO.getAae100())) {
/* 31 */       Ae07 a = new Ae07();
/* 32 */       a.setAac001(archivesalterCardfreezeDTO.getAac001());
/* 33 */       a.setAae100(archivesalterCardfreezeDTO.getAae100());
/* 34 */       session.save(a);
/* 35 */     } else if (Ae07Lst.size() == 1) {
/* 36 */       Ae07 a = Ae07Lst.get(0);
/* 37 */       a.setAae100(archivesalterCardfreezeDTO.getAae100());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\archivesalter\ArchivesalterCardfreezeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
