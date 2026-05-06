//ODA Generated JavaScript Stub for MedtijiancalverifyVS.java.queryByType
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryByTypeStub.js"></script>
function queryByType(eke054,eaz002,aac001,akc021,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke054 = eke054;
  ODA_TRANSMIT_OBJECT.eaz002 = eaz002;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.akc021 = akc021;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medtijiancalverify/QueryByTypeAction.do?method=queryByType',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

