//ODA Generated JavaScript Stub for PersonNotInsuredChangeVS.java.OpinionNotInsuredPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="OpinionNotInsuredPersonStub.js"></script>
function OpinionNotInsuredPerson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/personnotinsuredchange/OpinionNotInsuredPersonAction.do?method=OpinionNotInsuredPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

