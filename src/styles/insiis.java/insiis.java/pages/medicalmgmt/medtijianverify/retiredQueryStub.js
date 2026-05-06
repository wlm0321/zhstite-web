//ODA Generated JavaScript Stub for MedtijianverifyVS.java.retiredQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retiredQueryStub.js"></script>
function retiredQuery(eke054,eke084,eaz002,aac001,akc021,aae015beg,aae015end,eaz051,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke054 = eke054;
  ODA_TRANSMIT_OBJECT.eke084 = eke084;
  ODA_TRANSMIT_OBJECT.eaz002 = eaz002;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.akc021 = akc021;
  ODA_TRANSMIT_OBJECT.aae015beg = aae015beg;
  ODA_TRANSMIT_OBJECT.aae015end = aae015end;
  ODA_TRANSMIT_OBJECT.eaz051 = eaz051;
  
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medtijianverify/RetiredQueryAction.do?method=retiredQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

