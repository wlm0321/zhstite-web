//ODA Generated JavaScript Stub for SubTurnsOutVS.java.getOldAgePayBaseInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOldAgePayBaseInfoStub.js"></script>
function getOldAgePayBaseInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/subturnsout/GetOldAgePayBaseInfoAction.do?method=getOldAgePayBaseInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

