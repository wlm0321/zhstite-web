//ODA Generated JavaScript Stub for InsureRegVS.java.getHangAccountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHangAccountInfoStub.js"></script>
function getHangAccountInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/GetHangAccountInfoAction.do?method=getHangAccountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

