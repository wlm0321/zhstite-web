//ODA Generated JavaScript Stub for ZxtxVS.java.ZxtxPljkcx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="ZxtxPljkcxStub.js"></script>
function ZxtxPljkcx(aab004,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab004 = aab004;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/zxtxInterface/ZxtxPljkcxAction.do?method=ZxtxPljkcx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

