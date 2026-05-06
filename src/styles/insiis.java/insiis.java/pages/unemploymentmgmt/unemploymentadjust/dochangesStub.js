//ODA Generated JavaScript Stub for UnemploymentAdjustVS.java.dochanges
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="dochangesStub.js"></script>
function dochanges(aae002,money,eab036,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.money = money;
  ODA_TRANSMIT_OBJECT.eab036 = eab036;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentadjust/DochangesAction.do?method=dochanges',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

