package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;

import com.insigma.odin.framework.AppException;
import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
import com.insigma.siis.local.util.KeyAndValueDTO;
import java.util.List;

public interface InsuranceRelationInterFace {
  public static final int rely = 1;
  
  public static final int exclusion = 2;
  
  public static final int binding = 3;
  
  KeyAndValueDTO<List<Ac02DTO>, List<Ac20DTO>> Relation(InsuranceRelationDTO paramInsuranceRelationDTO, String paramString) throws AppException;
}


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\InsuranceRelationInterFace.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
