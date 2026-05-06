//ODA Generated JavaScript Stub for ContractLetterVS.java.bestinfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="bestinfoStub.js"></script>
function bestinfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/BestinfoAction.do?method=bestinfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

