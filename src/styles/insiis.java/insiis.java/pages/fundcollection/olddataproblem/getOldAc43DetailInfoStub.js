//ODA Generated JavaScript Stub for OldDataProblemVS.java.getOldAc43DetailInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOldAc43DetailInfoStub.js"></script>
function getOldAc43DetailInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/olddataproblem/GetOldAc43DetailInfoAction.do?method=getOldAc43DetailInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

