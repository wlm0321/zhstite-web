//ODA Generated JavaScript Stub for UnempolymentinsVS.java.checkCanIns
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkCanInsStub.js"></script>
function checkCanIns(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unempolymentins/CheckCanInsAction.do?method=checkCanIns',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

