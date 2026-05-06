//ODA Generated JavaScript Stub for WorkQueryVS.java.personQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="personQueryStub.js"></script>
function personQuery(aac001,aab003,aab030,workplace1,aab020,aab021,aac004,eab009,aab019,aac009,cbsj,cbsj_1,tbsj,tbsj_1,aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001; 
  ODA_TRANSMIT_OBJECT.aab003 = aab003;
  ODA_TRANSMIT_OBJECT.aab030 = aab030;
  ODA_TRANSMIT_OBJECT.workplace1 = workplace1;
  ODA_TRANSMIT_OBJECT.aab020 = aab020;
  ODA_TRANSMIT_OBJECT.aab021 = aab021;
  ODA_TRANSMIT_OBJECT.aac004 = aac004;
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  ODA_TRANSMIT_OBJECT.aac009 = aac009;
  ODA_TRANSMIT_OBJECT.cbsj = cbsj;
  ODA_TRANSMIT_OBJECT.cbsj_1 = cbsj_1;
  ODA_TRANSMIT_OBJECT.tbsj = tbsj;
  ODA_TRANSMIT_OBJECT.tbsj_1 = tbsj_1;
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/workquery/PersonQueryAction.do?method=personQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

