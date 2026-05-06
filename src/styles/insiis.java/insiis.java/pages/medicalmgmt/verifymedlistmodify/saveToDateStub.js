//ODA Generated JavaScript Stub for VerifyMedListModifyVS.java.saveToDate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveToDateStub.js"></script>
function saveToDate(cdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cdto = cdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/verifymedlistmodify/SaveToDateAction.do?method=saveToDate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

