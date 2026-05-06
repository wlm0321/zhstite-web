//ODA Generated JavaScript Stub for InsureTakeLandVS.java.checkPersonInsuer
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInsuerStub.js"></script>
function checkPersonInsuer(aaz001,aac001,list3Data,eac066,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.list3Data = list3Data;
  ODA_TRANSMIT_OBJECT.eac066 = eac066;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesize/CheckPersonInsuerAction.do?method=checkPersonInsuer',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

