//ODA Generated JavaScript Stub for FixOncePayVS.java.selectLocalavg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectLocalavgStub.js"></script>
function selectLocalavg(ldgx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ldgx = ldgx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/fixoncepay/SelectLocalavgAction.do?method=selectLocalavg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

