//ODA Generated JavaScript Stub for TreatmentImportVS.java.checktreatmentinfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checktreatmentinfoStub.js"></script>
function checktreatmentinfo(info,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/treatmentimport/ChecktreatmentinfoAction.do?method=checktreatmentinfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

