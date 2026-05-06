//ODA Generated JavaScript Stub for OldAgeElementVS.java.newElementInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="newElementInfoStub.js"></script>
function newElementInfo(aac001,aae042,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/printPaymentVouchers/NewElementInfoAction.do?method=newElementInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

