//ODA Generated JavaScript Stub for PoliceDataMaintainVS.java.getBirthday
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBirthdayStub.js"></script>
function getBirthday(idCard,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.idCard = idCard;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/policedatamaintain/GetBirthdayAction.do?method=getBirthday',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

