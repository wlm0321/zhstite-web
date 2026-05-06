//ODA Generated JavaScript Stub for AccidentVS.java.select
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectStub.js"></script>
function select(aac001,aaz127,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz127 = aaz127;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/accident/SelectAction.do?method=select',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

