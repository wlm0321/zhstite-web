//ODA Generated JavaScript Stub for MergeEmployeeVS.java.checkEac001IsMainEac001OrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkEac001IsMainEac001OrNotStub.js"></script>
function checkEac001IsMainEac001OrNot(eac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/mergeemployee/CheckEac001IsMainEac001OrNotAction.do?method=checkEac001IsMainEac001OrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

