//ODA Generated JavaScript Stub for MedtijiancalreverifyVS.java.queryByRetype
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryByRetypeStub.js"></script>
function queryByRetype(eke054,aae016,aac001,akc021,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke054 = eke054;
  ODA_TRANSMIT_OBJECT.aae016 = aae016;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.akc021 = akc021;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medtijiancalreverify/QueryByRetypeAction.do?method=queryByRetype',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

