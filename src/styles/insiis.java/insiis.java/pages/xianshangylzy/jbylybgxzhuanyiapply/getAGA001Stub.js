//ODA Generated JavaScript Stub for JbylybgxZhuanyiApplyVS.java.getAGA001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAGA001Stub.js"></script>
function getAGA001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/jbylybgxzhuanyiapply/GetAGA001Action.do?method=getAGA001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

