//ODA Generated JavaScript Stub for LxInfoSelectVS.java.infoBB02
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoBB02Stub.js"></script>
function infoBB02(tyshxydm,lxlx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.tyshxydm = tyshxydm;
  ODA_TRANSMIT_OBJECT.lxlx = lxlx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/InfoBB02Action.do?method=infoBB02',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

