//ODA Generated JavaScript Stub for ChronicDiseaseRegSaveVS.java.getMedicineById
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicineByIdStub.js"></script>
function getMedicineById(eiDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eiDTO = eiDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/chronicdiseaseregsave/GetMedicineByIdAction.do?method=getMedicineById',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

