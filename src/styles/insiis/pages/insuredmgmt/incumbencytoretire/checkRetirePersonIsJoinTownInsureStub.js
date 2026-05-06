//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.checkRetirePersonIsJoinTownInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkRetirePersonIsJoinTownInsureStub.js"></script>
function checkRetirePersonIsJoinTownInsure(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/CheckRetirePersonIsJoinTownInsureAction.do?method=checkRetirePersonIsJoinTownInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

