//ODA Generated JavaScript Stub for FixToOncePayVS.java.selectLocalavg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectLocalavgStub.js"></script>
function selectLocalavg(alc020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.alc020 = alc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/fixtooncepay/SelectLocalavgAction.do?method=selectLocalavg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

