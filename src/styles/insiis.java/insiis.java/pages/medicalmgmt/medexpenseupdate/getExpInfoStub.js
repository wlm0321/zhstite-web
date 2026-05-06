//ODA Generated JavaScript Stub for MedExpenseUpdateVS.java.getExpInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getExpInfoStub.js"></script>
function getExpInfo(merDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.merDTO = merDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medexpenseupdate/GetExpInfoAction.do?method=getExpInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

