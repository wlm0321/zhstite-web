//ODA Generated JavaScript Stub for LxInfoSelectVS.java.infoBB01
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoBB01Stub.js"></script>
function infoBB01(aab001,aab019,lxlx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  ODA_TRANSMIT_OBJECT.lxlx = lxlx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/InfoBB01Action.do?method=infoBB01',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

