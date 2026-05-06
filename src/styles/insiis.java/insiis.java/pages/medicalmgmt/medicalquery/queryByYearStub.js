//ODA Generated JavaScript Stub for MedicalQueryVS.java.queryByYear
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryByYearStub.js"></script>
function queryByYear(aac001,year,eae020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.year = year;
  ODA_TRANSMIT_OBJECT.eae020 = eae020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalquery/QueryByYearAction.do?method=queryByYear',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

