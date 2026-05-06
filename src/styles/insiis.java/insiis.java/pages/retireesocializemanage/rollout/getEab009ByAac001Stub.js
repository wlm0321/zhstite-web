//ODA Generated JavaScript Stub for RollOutVS.java.getEab009ByAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEab009ByAac001Stub.js"></script>
function getEab009ByAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/rollout/GetEab009ByAac001Action.do?method=getEab009ByAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

