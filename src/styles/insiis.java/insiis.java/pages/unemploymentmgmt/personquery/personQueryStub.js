//ODA Generated JavaScript Stub for PersonQueryVS.java.personQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="personQueryStub.js"></script>
function personQuery(aac001,ajc093,eab036,aac004,aac011,aac005,aac033,aab004,aac006,aac006_1,num,ajc090,ajc090_1,ejc004,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.ajc093 = ajc093;
  ODA_TRANSMIT_OBJECT.eab036 = eab036;
  ODA_TRANSMIT_OBJECT.aac004 = aac004;
  ODA_TRANSMIT_OBJECT.aac011 = aac011;
  ODA_TRANSMIT_OBJECT.aac005 = aac005;
  ODA_TRANSMIT_OBJECT.aac033 = aac033;
  ODA_TRANSMIT_OBJECT.aab004 = aab004;
  ODA_TRANSMIT_OBJECT.aac006 = aac006;
  ODA_TRANSMIT_OBJECT.aac006_1 = aac006_1;
  ODA_TRANSMIT_OBJECT.num = num;
  ODA_TRANSMIT_OBJECT.ajc090 = ajc090;
  ODA_TRANSMIT_OBJECT.ajc090_1 = ajc090_1;
  ODA_TRANSMIT_OBJECT.ejc004 = ejc004;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/personquery/PersonQueryAction.do?method=personQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

