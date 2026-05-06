//ODA Generated JavaScript Stub for ExamInfoMaintainVS.java.checkAae040
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAae040Stub.js"></script>
function checkAae040(aac001,aae001,aae040,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.aae040 = aae040;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/examinfomaintain/CheckAae040Action.do?method=checkAae040',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

