//ODA Generated JavaScript Stub for ylydzrShVS.java.checkPersonIsMedicalTransferOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonIsMedicalTransferOrNotStub.js"></script>
function checkPersonIsMedicalTransferOrNot(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/ybzr/CheckPersonIsMedicalTransferOrNotAction.do?method=checkPersonIsMedicalTransferOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

