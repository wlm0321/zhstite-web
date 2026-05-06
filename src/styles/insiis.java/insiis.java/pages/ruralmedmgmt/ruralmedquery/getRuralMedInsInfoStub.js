//ODA Generated JavaScript Stub for RuralMedQueryVS.java.getRuralMedInsInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRuralMedInsInfoStub.js"></script>
function getRuralMedInsInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedquery/GetRuralMedInsInfoAction.do?method=getRuralMedInsInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

