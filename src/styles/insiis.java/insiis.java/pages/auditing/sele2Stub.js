//ODA Generated JavaScript Stub for GG02VS.java.sele2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="sele2Stub.js"></script>
function sele2(opseno,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.opseno = opseno;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/Sele2Action.do?method=sele2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

