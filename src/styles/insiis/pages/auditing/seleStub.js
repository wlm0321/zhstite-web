//ODA Generated JavaScript Stub for GG02VS.java.sele
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleStub.js"></script>
function sele(opesno,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.opesno = opesno;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/SeleAction.do?method=sele',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

