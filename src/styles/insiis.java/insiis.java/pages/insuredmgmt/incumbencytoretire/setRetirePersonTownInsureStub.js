//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.setRetirePersonTownInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="setRetirePersonTownInsureStub.js"></script>
function setRetirePersonTownInsure(aac001,marker,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.marker = marker;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/SetRetirePersonTownInsureAction.do?method=setRetirePersonTownInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

