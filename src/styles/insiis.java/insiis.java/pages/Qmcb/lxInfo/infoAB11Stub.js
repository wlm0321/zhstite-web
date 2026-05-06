//ODA Generated JavaScript Stub for LxInfoSelectVS.java.infoAB11
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoAB11Stub.js"></script>
function infoAB11(aab001,aab019,lxlx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  ODA_TRANSMIT_OBJECT.lxlx = lxlx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/InfoAB11Action.do?method=infoAB11',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

