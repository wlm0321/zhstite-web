//ODA Generated JavaScript Stub for FundTransinAlterVS.java.getPersonName
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonNameStub.js"></script>
function getPersonName(aae140,aaz001,ead014,aae002,ead131,ead138,aae135,aac003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.ead014 = ead014;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.ead131 = ead131;
  ODA_TRANSMIT_OBJECT.ead138 = ead138;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/fundtransinalter/GetPersonNameAction.do?method=getPersonName',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

