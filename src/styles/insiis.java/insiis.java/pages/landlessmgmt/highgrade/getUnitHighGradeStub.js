//ODA Generated JavaScript Stub for InsuredRegisterVS.java.getUnitHighGrade
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnitHighGradeStub.js"></script>
function getUnitHighGrade(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/highgrade/GetUnitHighGradeAction.do?method=getUnitHighGrade',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

