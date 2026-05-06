//ODA Generated JavaScript Stub for NewPeopleVS.java.checkPersonBatchInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
function checkPersonBatchInsureInfo(list2Data,aaa121,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.list2Data = list2Data;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/civildatacheck/CheckPersonBatchInsureInfoAction.do?method=checkPersonBatchInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

