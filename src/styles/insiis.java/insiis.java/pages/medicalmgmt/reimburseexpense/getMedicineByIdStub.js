//ODA Generated JavaScript Stub for ReiExpVS.java.getMedicineById
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicineByIdStub.js"></script>
function getMedicineById(eiDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eiDTO = eiDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/GetMedicineByIdAction.do?method=getMedicineById',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,false,false);
}

