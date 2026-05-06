//ODA Generated JavaScript Stub for OldDataProblemVS.java.getAc43DetailInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAc43DetailInfoStub.js"></script>
function getAc43DetailInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/olddataproblem/GetAc43DetailInfoAction.do?method=getAc43DetailInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

